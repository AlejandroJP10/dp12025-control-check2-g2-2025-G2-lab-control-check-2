import { useEffect, useState } from "react";
import { Table } from "reactstrap";
import tokenService from "../../services/token.service";

const jwt = tokenService.getLocalAccessToken();

export default function HistoricalRecord({ id }) {
  const [record, setRecord] = useState(null);

  useEffect(() => {
    fetch(`/api/v1/federation/${id}/records`, {
      headers: jwt ? { Authorization: `Bearer ${jwt}` } : {},
    })
      .then((response) => response.json())
      .then((data) => setRecord(data))
      .catch((error) => console.log(error));
  }, [id]);

  if (!record) {
    return <div>Loading...</div>;
  }

  return (
    <div>
      <h1>{record.federationData}</h1>
      <Table aria-label="events">
        <thead>
          <tr>
            <th>Event name</th>
            <th>Participants</th>
          </tr>
        </thead>
        <tbody>
          {(record.events || []).map((event, index) => (
            <tr key={index}>
              <td>{event.eventName}</td>
              <td>
                <ul>
                  {(event.participants || []).map((username) => (
                    <li key={username}>{username}</li>
                  ))}
                </ul>
              </td>
            </tr>
          ))}
        </tbody>
      </Table>
    </div>
  );
}
